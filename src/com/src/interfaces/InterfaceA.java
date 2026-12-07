package com.src.interfaces;

public interface InterfaceA {
    default void showMessage(){
        System.out.println("Message from interface A");
    }
}
