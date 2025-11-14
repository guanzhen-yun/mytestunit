package com.example.mytestunit;

import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

import org.junit.Test;

import java.util.LinkedList;

public class MockStubDemo {

    @Test
    public void mockStubTest() {
        LinkedList mockedList = mock(LinkedList.class);

        when(mockedList.get(0)).thenReturn("first");
        when(mockedList.get(1)).thenThrow(new RuntimeException());

        System.out.println(mockedList.get(0)); //first

        System.out.println(mockedList.get(1));  //抛出运行时异常

        System.out.println(mockedList.get(999)); //null

    }
}
