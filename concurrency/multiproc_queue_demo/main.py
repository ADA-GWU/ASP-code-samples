from __future__ import annotations

import multiprocessing as mp
import os
import signal

from adder import add_two
from multiplier import multiply_by_two

def create_queues():
    return {
            "input_queue": mp.Queue(maxsize=10),
            "multip_queue": mp.Queue(maxsize=10),
            }

def start_processes(queues: dict[str, mp.Queue]):
    processes: list[mp.Process] = []

    adder_proc = mp.Process(
            name="adder",
            target=add_two,
            kwargs={
                "input_queue": queues["input_queue"],
                "multip_queue": queues["multip_queue"],
                }
            )

    multip_proc = mp.Process(
            name="multiplier",
            target=multiply_by_two,
            kwargs={
                "multip_queue": queues["multip_queue"],
                }
            )

    processes.extend([adder_proc, multip_proc])

    for proc in processes:
        proc.start()
        print(f"The main process started {proc.name} pid={proc.pid}")

    return processes

def stop_processes(processes: list[mp.Process], timeout: float = 5.0) -> None:
    for proc in processes:
        if proc.is_alive():
            proc.join(timeout=timeout)

    for proc in processes:
        if proc.is_alive():
            print(f"[MAIN] terminating stuck process {proc.name} pid={proc.id}")
            proc.terminate()

# in case if there was OS-level stop, like Ctrl^C
def install_signal_handlers(processes: list[mp.Process]) -> None:
    def _handler(signum: int, frame: Any) -> None:
        stop_processes(processes)
        sys.exit(128 + signum)

    signal.signal(signal.SIGINT, _handler)
    signal.signal(signal.SIGTERM, _handler)

def main() -> None:
    queues = create_queues()
    queues["input_queue"].put(5)
    queues["input_queue"].put(6)
    queues["input_queue"].put(-1)
    
    processes: list[mp.Process] = []

    processes = start_processes(queues)
    install_signal_handlers(processes)

    for proc in processes:
        proc.join()

    stop_processes(processes)


if __name__ == "__main__":
    main()

