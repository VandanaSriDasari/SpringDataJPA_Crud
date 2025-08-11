package com.dvs.service;

import com.dvs.beans.MovieBean;

public interface MovieService {
 
	public int addMovie(MovieBean movieBean);
	
	public MovieBean updateMovie(MovieBean movieBean);
	public void deleteMovie(Integer id);
	public MovieBean findMovieById(int id);
}
