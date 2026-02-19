class MyHashSet(object):

    def __init__(self):
        self.size = 1000
        self.buckets = [[] for _ in range(self.size)]
    def _hash(self,key):
        return key%self.size

    def add(self, key):
        index = self._hash(key)
        bucket = self.buckets[index]
        for k in bucket:
            if k==key:
                return
        bucket.append(key)
        

    def remove(self, key):
        index = self._hash(key)
        bucket = self.buckets[index]
        for i,k in enumerate(bucket):
            if k==key:
                bucket.pop(i)
                return

    def contains(self, key):
        index = self._hash(key)
        bucket = self.buckets[index]
        for k in bucket:
            if k==key:
                return True
        return False
        


# Your MyHashSet object will be instantiated and called as such:
# obj = MyHashSet()
# obj.add(key)
# obj.remove(key)
# param_3 = obj.contains(key)
