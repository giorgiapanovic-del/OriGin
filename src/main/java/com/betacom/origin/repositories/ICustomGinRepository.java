package com.betacom.origin.repositories;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.betacom.origin.models.CustomGin;

@Repository
public interface ICustomGinRepository
        extends JpaRepository<CustomGin, Integer> {

    List<CustomGin> findAllByUserId(Integer userId);

    List<CustomGin> findAllByUserIdAndStatus(
            Integer userId, String status);

    Optional<CustomGin> findByIdAndUser_Id(
            Integer id, Integer userId);
}