package com.dvs.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.dvs.beans.MovieBean;
import com.dvs.dao.MovieDAO;
import com.dvs.dao.MovieDAOWrapper;


@Service
public class MovieServiceImpl implements MovieService {
	
	@Autowired
	MovieDAOWrapper moviedaoWrapper;

	@Override
	public int addMovie(MovieBean movieBean) {
		// TODO Auto-generated method stub
		return moviedaoWrapper.addMovie(movieBean);
	}



	@Override
	public MovieBean updateMovie(MovieBean movieBean) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public void deleteMovie(Integer id) {
		// TODO Auto-generated method stub
		moviedaoWrapper.deleteMovie(id);
	}

	@Override
	public MovieBean findMovieById(int id) {
		// TODO Auto-generated method stub
		return moviedaoWrapper.findMovieById(id);
	}


	
	

}
