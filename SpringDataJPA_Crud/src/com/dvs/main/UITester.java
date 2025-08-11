package com.dvs.main;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

import com.dvs.beans.MovieBean;
import com.dvs.service.MovieService;
import com.dvs.service.MovieServiceImpl;

public class UITester {

	
	public static void main(String[] args) {
		ApplicationContext context = new ClassPathXmlApplicationContext("com/dvs/resources/spring-main.xml");
		MovieServiceImpl movieService = (MovieServiceImpl) context.getBean("movieServiceImpl");
		
		
		//addMovie(movieService);
		//findMovieById(movieService);
		//updateMovie(movieService);
		deleteMovie(movieService);
	}

	private static void deleteMovie(MovieService movieService) {
		// TODO Auto-generated method stub
		Integer id=2;
		movieService.deleteMovie(id);
		System.out.println("deletion done");
		
	}

	private static void updateMovie(MovieService movieService) {
		// TODO Auto-generated method stub
		MovieBean bean = new MovieBean();
		bean.setId(3);
		bean.setName("Pushpa");
		bean = movieService.updateMovie(bean);
		if(bean!=null)
			System.out.println(bean);
		
	}

	private static void findMovieById(MovieService movieService) {
		// TODO Auto-generated method stub
		
		int id = 1;
		MovieBean mbean = movieService.findMovieById(id);
		if(mbean!=null)
			System.out.println(mbean);
		
		
	}
	

	private static void addMovie(MovieService movieService) {
		// TODO Auto-generated method stub
		int rows=0;
		MovieBean mbean= new MovieBean();
		mbean.setName("RRR");
		
		 rows = movieService.addMovie(mbean);
		
		if(rows>0) {
			System.out.println(rows+" rows added");
		}
	}
}
