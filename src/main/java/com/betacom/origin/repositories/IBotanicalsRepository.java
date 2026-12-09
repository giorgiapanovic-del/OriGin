package com.betacom.origin.repositories;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.betacom.origin.models.Botanicals;

@Repository
public interface IBotanicalsRepository extends JpaRepository<Botanicals, Integer> {

    List<Botanicals> findAllByIsAvailableTrue();

    List<Botanicals> findAllByCategory_IdAndIsAvailableTrue(Integer categoryId);

}
