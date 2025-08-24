package com.example.demo41.dao;

import java.util.List;

import com.example.demo41.entity.Tarefa;

public interface TarefaDao {
	void save(Tarefa tarefa);
	void update(Tarefa tarefa);
	void delete(Long id);
	Tarefa findById(Long id);
	List<Tarefa> findAll();
}