package test.test;

import java.nio.file.attribute.AclEntry;

public class Test {
	
	public static void main(String[] args) {

	    String test = null;

	    try {
	        test = "sdsddsd";

	        String threadTest = test;

	        Thread thread = new Thread(() -> runThread(threadTest));
	        thread.start();

	        test = null;

	    } catch (Exception e) {
	        e.printStackTrace();
	    }finally {
	    	if(test!= null) {
	    		System.out.println("not null!!");
	    	}else {
	    		System.out.println("null!!");
	    	}
	    }
	}

	public static void runThread(String test) {
	    try {
	        Thread.sleep(3000);

	        System.out.println("Thread test = " + test);

	    } catch (InterruptedException e) {
	        Thread.currentThread().interrupt();
	    }
	}
}
