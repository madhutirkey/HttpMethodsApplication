package com.crudoperation.assembler;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

import org.springframework.stereotype.Component;

import com.crudoperation.entity.FileEntity;
import com.crudoperation.model.FileResponseListModel;
import com.crudoperation.model.FileResponseModel;
import com.crudoperation.model.FileStatusListModel;
import com.crudoperation.model.FileStatusModel;

@Component
public class FileListAssembler {
	
	public List<FileEntity> dtoToMetaDataEntity(FileStatusListModel datainsert,Integer nextValMySequence) {
		List<FileEntity> entitylist=new ArrayList<>();
		for(FileStatusModel filelist:datainsert.getFilelist()) {
			entitylist.add(FileEntity.builder().filename(filelist.getFilename())
					.uploadts(filelist.getUploadts())
					.uniquefilename(filelist.getUniquefilename())
					.filesize(filelist.getFilesize())
					//.filecorrelationid(UUID.randomUUID())
					.datatransferid(nextValMySequence)
					.channelname(datainsert.getChannelname())
					.pcid(datainsert.getPcid())
					.planlist(datainsert.getPlanlist())
					.client_id(datainsert.getClientId())
					.filestatus(datainsert.getFilestatus())
					.build());
		}
		
		return entitylist;
	}
	
	public List<FileResponseListModel> metaDataEntityTodo(List<FileEntity> filelist) {
		List<FileResponseModel> fileresponse=new ArrayList<>();
		
		for(FileEntity fileEntity:filelist) {
			fileresponse.add(FileResponseModel.builder().filecorrelationid(fileEntity.getFilecorrelationid())
					//.filename(fileEntity.getFilename())
					//.uniquefilename(fileEntity.getUniquefilename())
					.build());
			
		}
		return  List.of(FileResponseListModel.builder().datatransferid(filelist.get(0).getDatatransferid())
				.message("success")
				.fileIdsList(fileresponse)
				.build());
		

	}
	
}
