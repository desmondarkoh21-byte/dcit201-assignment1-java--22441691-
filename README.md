# dcit201-assignment1-java--22441691-
 dcit201 JAVA assignment 1
Desmond Arkoh-22441691
dcit201-assignment1-java-22441691
The class does not have a setBalance() method because we do not want people to change the wallet balance anyhow. The balance should only change when someone makes a successful deposit, withdrawal or transfer. This helps to prevent people from adding money to their wallets without actually depositing it.The class also does not have a getPin() method because the PIN is private and should not be seen by other people. If a getPin() method were provided, someone could easily access the wallet owner's PIN, which could cause security problems.
If the balance were public, anyone could change it directly without following the proper wallet procedures. For example, someone could increase their balance without depositing money or reduce it without making a withdrawal. This could also cause problems with the transaction count and daily withdrawal limit.
Therefore, making the balance and PIN private helps to protect the wallet and makes sure that all transactions follow the correct rules.
