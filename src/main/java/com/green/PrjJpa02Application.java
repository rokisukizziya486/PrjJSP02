package com.green;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import com.green.repository.ArticleRepository;

@SpringBootApplication
public class PrjJpa02Application {

	public static void main(String[] args) {
		SpringApplication.run(PrjJpa02Application.class, args);
	}
	// 단위(Unut) 테스트를 위한 코드 작성
		@Test
		public void test1() {
			double d1 = 10;
			double d2 = 3;
			double d = d1 / d2;
			System.out.println( d );
		
		  //  assertEquals( d, 3.3);          // 두값을 비교
			  assertEquals( d, 3.3, 0.1);     // 오차범위 (-0~+0.1.1)
		}

        @Test
        void test2() {
        	long totCnt = articleRepository.count();
        	System.out.println(totCnt);
        	
        	assertEquals(totCnt, 6);
        	
        }
}
