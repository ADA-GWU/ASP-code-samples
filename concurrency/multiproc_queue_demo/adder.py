from __future__ import annotations

import queue
import os

def add_two(input_queue, multip_queue):
    os.sched_setaffinity(0,{1})

    stop_proc = False

    while not stop_proc:
        item  = input_queue.get()
        num = int(item)
        if num == -1:
            multip_queue.put_nowait(item)
            stop_proc = True
            break

        multip_queue.put_nowait(num+2)



