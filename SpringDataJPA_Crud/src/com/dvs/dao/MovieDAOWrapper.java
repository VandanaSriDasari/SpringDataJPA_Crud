package com.dvs.dao;

import java.util.Optional;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.Persistence;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import com.dvs.beans.MovieBean;
import com.dvs.entity.MovieEntity;

@Repository
public class MovieDAOWrapper {

	@Autowired
	MovieDAO movieDao;
	
	
	public MovieBean findMovieById(Integer id) {
		MovieBean movieBean = null;
		
		MovieEntity movieEntity = movieDao.findById(id).orElseThrow(()-> new RuntimeException("Movie Not Found"));
				
	
			movieBean = convertEntitytoBean(movieEntity);

		
		return movieBean;
	}

	public int addMovie(MovieBean movieBean) {
		// TODO Auto-generated method stub
		int id=0;
		MovieEntity movieEntity = convertBeantoEntity(movieBean);
		
		MovieEntity savedEntity = movieDao.save(movieEntity);

		id = savedEntity.getId();
	
		return id;
	}



	private MovieEntity convertBeantoEntity(MovieBean movieBean) {
		// TODO Auto-generated method stub
		MovieEntity entity = new MovieEntity();
		entity.setName(movieBean.getName());
		return entity ;
	}

	private MovieBean convertEntitytoBean(MovieEntity movieEntity) {
		MovieBean bean = new MovieBean();
		bean.setId(movieEntity.getId());
		bean.setName(movieEntity.getName());
		return bean;

	}

	
	public MovieBean updateMovie(MovieBean movieBean) {
		// TODO Auto-generated method stub
		EntityManagerFactory emf= Persistence.createEntityManagerFactory("unit1");
		EntityManager em=emf.createEntityManager();
		MovieEntity movieEntity = em.find(MovieEntity.class, movieBean.getId());
		if(movieEntity!=null) {
		em.getTransaction().begin();
		
		movieEntity.setName(movieBean.getName());
		em.getTransaction().commit();
		movieBean = convertEntitytoBean(movieEntity);
		}

		em.close();
		emf.close();
		return movieBean;
	}


	public void deleteMovie(Integer id) {
		// TODO Auto-generated method stub
	
	
		
			movieDao.deleteById(id);
		
	
	
	}
}
