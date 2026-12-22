package com.example.demo.dao;

import com.example.demo.entity.State;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.repository.query.Param;
import org.springframework.data.rest.core.annotation.RepositoryRestResource;
import org.springframework.web.bind.annotation.CrossOrigin;

import java.util.List;

/**
 * Provides access to state and province data.
 */
@RepositoryRestResource
public interface StateRepository extends JpaRepository<State, Integer> {
    /**
     * Finds all states that belong to a selected country.
     * @param code the country code
     * @return a list of states in the country
     */
    List<State> findByCountryCode(@Param("code") String code);
}
