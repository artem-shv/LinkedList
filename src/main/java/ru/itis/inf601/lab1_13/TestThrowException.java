package ru.itis.inf601.lab1_13;

import  ru.itis.inf601.lab1_13.linkedlist.ILinkedList;
import  ru.itis.inf601.lab1_13.linkedlist.LinkedListImpl;


public class TestThrowException {
    public static void main(String[] args) {
        ILinkedList list = new LinkedListImpl();
        try {
            list.pop();
        } catch (Exception /*(RuntimeException)*/ e) {
            System.out.println(e.getMessage());
        }

        System.out.println("продолжаем работать");
        }
    }

