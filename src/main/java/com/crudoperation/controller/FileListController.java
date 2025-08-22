package com.crudoperation.controller;

import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import java.util.List;

import javax.validation.Valid;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.crudoperation.model.FileResponseListModel;
import com.crudoperation.model.FileStatusListModel;
import com.crudoperation.service.FileListService;

import lombok.extern.log4j.Log4j2;

@RestController
@Validated
@Log4j2
public class FileListController {
	
	@Autowired
    private FileListService filestatuslistservice;
	
	
	@PostMapping(path = "/file/request/send/response/get")
	public ResponseEntity<List<FileResponseListModel>> planFilecontrol(@Valid @RequestBody FileStatusListModel datainsert){
		//String encoded=URLEncoder.encode(datainsert.getClientId(),StandardCharsets.UTF_8);
		//log.info(encoded);
		return new ResponseEntity<List<FileResponseListModel>>(filestatuslistservice.postFileList(datainsert),HttpStatus.CREATED);
	}
}
