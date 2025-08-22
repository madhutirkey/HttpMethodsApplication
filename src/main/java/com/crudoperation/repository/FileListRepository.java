package com.crudoperation.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.crudoperation.entity.FileEntity;

public interface FileListRepository extends JpaRepository<FileEntity, String> {
	@Query(value="select nextval('serialnum_sequence')",nativeQuery=true)
	public Integer getNextValMySequence();
	
	@Query(value="select max(cast(filecorrelationid as integer))+1 from file_tbl",nativeQuery=true)
	public String getFilecorrelationId();

}
