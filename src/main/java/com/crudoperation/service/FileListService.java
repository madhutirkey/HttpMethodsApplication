package com.crudoperation.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.crudoperation.assembler.FileListAssembler;
import com.crudoperation.entity.FileEntity;
import com.crudoperation.model.FileResponseListModel;
import com.crudoperation.model.FileStatusListModel;
import com.crudoperation.repository.FileListRepository;

@Service
public class FileListService {
	
	@Autowired
	FileListRepository filelistrepo;
	
	@Autowired
	FileListAssembler filelistAsseb;
	
	
	  
	public List<FileResponseListModel> postFileList(FileStatusListModel datainsert) {
		
		Integer nextValMySequence =filelistrepo.getNextValMySequence();
		//Integer clientId = Integer.valueOf(datainsert.getClientId());
		   //int clientId = Integer.parseInt(datainsert.getClientId());
		//String filecorrelationId=filelistrepo.getFilecorrelationId();
		//List<FileEntity> dtoToMetaDataEntity=filelistAsseb.dtoToMetaDataEntity(datainsert,nextValMySequence,filecorrelationId);
		List<FileEntity> dtoToMetaDataEntity=filelistAsseb.dtoToMetaDataEntity(datainsert,nextValMySequence);
		List<FileEntity> save1=filelistrepo.saveAll(dtoToMetaDataEntity);
		return filelistAsseb.metaDataEntityTodo(save1);
	}
	

}
