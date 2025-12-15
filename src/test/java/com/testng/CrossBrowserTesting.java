package com.testng;

import org.testng.annotations.Ignore;
import org.testng.annotations.Test;

import com.base.Base_Class;

public class CrossBrowserTesting extends Base_Class{
	@Test
	private void chrome() {
		browserLaunch("chrome");
		getUrl("https://www.google.com/?zx=1765797625687&no_sw_cr=1");
		System.out.println("BROWSER ID: "+Thread.currentThread().getId());
	}
	@Test(enabled = false)
	private void firefox() {
		browserLaunch("firefox");
		getUrl("https://www.google.com/?zx=1765797625687&no_sw_cr=1");
		System.out.println("BROWSER ID: "+Thread.currentThread().getId());
	}
	@Ignore
	@Test
	private void edge() {
		browserLaunch("edge");
		getUrl("https://www.google.com/?zx=1765797625687&no_sw_cr=1");
		System.out.println("BROWSER ID: "+Thread.currentThread().getId());
	}

}
