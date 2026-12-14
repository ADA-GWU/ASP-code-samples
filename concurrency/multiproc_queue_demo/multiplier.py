from __future__ import annotations

import queue
import os

def multiply_by_two(multip_queue):
    os.sched_setaffinity(0,{2})

    stop_proc = False

    while not stop_proc:
        item = multip_queue.get()

        num = int(item)

        if num == -1:
            stop_proc = True
            break

        print("Answer is: ",num*2)
