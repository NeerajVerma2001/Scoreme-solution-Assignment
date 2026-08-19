1. What is the exact cause of ConcurrentModificationException in Java?

ConcurrentModificationException happens when we modify a collection while we are iterating over it using an Iterator or for-each loop.

In this case, the ArrayList iterator notices that the list was changed after the iterator was created. That's why checkForComodification() and next() are shown in the stack trace.

2. What code pattern at line 142 most likely triggered this error?
for (Transaction transaction : transactions) {
    if (shouldRemove(transaction)) {
        transactions.remove(transaction);
    }
}
Here, transactions.remove() changes the list while the loop is still running. Because of this, the iterator detects the change and throws ConcurrentModificationException.
Another possibility is that some other thread modified the same list while it was being iterated. But based on the stack trace, removing from the list inside the for-each loop looks like the more likely reason.

3. Provide the minimal code change that resolves this safely.

If we are removing elements while iterating, we should use the iterator's remove() method.
Iterator<Transaction> iterator = transactions.iterator();

while (iterator.hasNext()) {
    Transaction transaction = iterator.next();

    if (shouldRemove(transaction)) {
        iterator.remove();
    }
}
iterator.remove() is safe because it updates the iterator properly.
If line 142 is using transactions.remove() inside a for-each loop, we need to change it to use an explicit Iterator. Just using remove()inside the existing for-each loop will still cause the same issue.
