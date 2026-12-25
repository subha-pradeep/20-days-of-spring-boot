package com.subha;

public class TransferService {
    private String fromAccount;
    private String toAccount;

    public TransferService(String fromAccount,String toAccount){
        this.fromAccount=fromAccount;
        this.toAccount=toAccount;
    }

    public void transfer(){
        System.out.println("This is the transfer method inside TransferService class.");
        System.out.println("The sender is "+fromAccount);
        System.out.println("The receiver is "+toAccount);
    }
}
