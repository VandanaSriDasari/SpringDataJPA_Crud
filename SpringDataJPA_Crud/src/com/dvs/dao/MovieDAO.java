package com.dvs.dao;

import org.springframework.data.repository.CrudRepository;

import com.dvs.entity.MovieEntity;


public interface MovieDAO extends CrudRepository<MovieEntity, Integer>{

	/*
	 * public int addMovie(MovieBean movieBean); public MovieBean findMovie(Integer
	 * id); public MovieBean updateMovie(MovieBean movieBean); public MovieBean
	 * deleteMovie(int id);
	 */
}
