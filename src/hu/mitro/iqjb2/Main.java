/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package hu.mitro.iqjb2;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

import static java.util.Comparator.comparing;

/**
 * These tasks are by Attila Vincze of IQSOFT-John Bryce
 * @author avincze
 */
public class Main {

    public static void main(String[] args) {
        List<Transaction> transactions = getTransactions();

        // Query 1: Find all transactions from year 2011
        // and sort them by value (small to high).
        List<Transaction> transactionsOf2011 = transactions.stream()
                .filter(transaction -> transaction.getYear() == 2011)
                .sorted(comparing(Transaction::getValue))
                .toList();
        System.out.println(transactionsOf2011);

        // Query 2: What are all the unique cities where 
        // the traders work?
        List<String> uniqueCities = transactions.stream()
                .map(Transaction::getTrader)
                .map(Trader::getCity)
                .distinct()
                .toList();
        System.out.println(uniqueCities);

        // Query 3: Find all traders from Cambridge and 
        // sort them by name.
        List<String> cambridgeTraders = transactions.stream()
                .map(Transaction::getTrader)
                .filter(trader -> trader.getCity().equals("Cambridge"))
                .map(Trader::getName)
                .distinct()
                .sorted()
                .toList();
        System.out.println(cambridgeTraders);

        // Query 4: Return a string of all traders’ names 
        // sorted alphabetically.
        String traders = transactions.stream()
                .map(Transaction::getTrader)
                .map(Trader::getName)
                .distinct()
                .sorted()
                .collect(Collectors.joining(", "));
        System.out.println(traders);

        // Query 5: Are there any trader based in Milan?
        List<Trader> milanTrader = transactions.stream()
                .map(Transaction::getTrader)
                .filter(trader -> trader.getCity().equals("Milan"))
                .distinct()
                .toList();
        milanTrader.forEach(trader -> System.out.println("Trader in Milan: " + trader));

        // Query 6: Print all transactions values.
        transactions.stream()
                .map(Transaction::getValue)
                .forEach(System.out::println);

        // Query 7: What's the highest value in 
        // all the transactions?
        transactions.stream()
                .map(Transaction::getValue)
                .max(Integer::compareTo)
                .ifPresent(transaction -> System.out.println("Max value of transaction: " + transaction));

        // Query 8: Find the transaction 
        // with the smallest value
        transactions.stream()
                .map(Transaction::getValue)
                .min(Integer::compareTo)
                .ifPresent(transaction -> System.out.println("Min value of transaction: " + transaction));
    }

    private static List<Transaction> getTransactions() {
        Trader raoul = new Trader("Raoul", "Cambridge");
        Trader mario = new Trader("Mario", "Milan");
        Trader alan = new Trader("Alan", "Cambridge");
        Trader brian = new Trader("Brian", "Cambridge");

        return Arrays.asList(
                new Transaction(brian, 2011, 300),
                new Transaction(raoul, 2012, 1000),
                new Transaction(raoul, 2011, 400),
                new Transaction(mario, 2012, 710),
                new Transaction(mario, 2012, 700),
                new Transaction(alan, 2012, 950)
        );
    }

}
