import heapq

class PriorityQueue:
    def __init__(self):
        self.queue = []

    def push(self, item, priority):
        heapq.heappush(self.queue, (-priority, item))

    def pop(self):
        if len(self.queue) == 0:
            return None
        priority, item = heapq.heappop(self.queue)
        return item


pq = PriorityQueue()

n = int(input("Enter number of tasks: "))

for i in range(n):
    task = input("Enter task name: ")
    priority = int(input("Enter priority: "))
    pq.push(task, priority)


print("Queue:", pq.queue)
print("Pop:", pq.pop())
print("Pop:", pq.pop())
print("Pop:", pq.pop())
print("Pop:", pq.pop())