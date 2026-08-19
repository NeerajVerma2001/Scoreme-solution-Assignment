public List<LoanAccount> getOverdueLoans(List<LoanAccount> accounts) {
    // FIX: Initialize the result list to avoid NullPointerException on add().
    List<LoanAccount> result = new ArrayList<>();

    for (LoanAccount account : accounts) {
        // FIX: dueDate may be null for restructured accounts.
        if (account.getDueDate() != null &&
            account.getDueDate().before(new Date())) {

            // FIX: Zero outstanding balance should also be considered overdue.
            if (account.getOutstandingBalance() >= 0) {
                result.add(account);
            }
        }
    }

    return result;
}   