package com.crudoperation.model;

import java.util.Date;

import javax.persistence.Temporal;
import javax.persistence.TemporalType;
import javax.validation.constraints.NotEmpty;
import javax.validation.constraints.NotNull;
import javax.validation.constraints.Past;

import com.crudoperation.annotation.ValiClientId;
import com.crudoperation.entity.FileEntity;
import com.crudoperation.exception.CustomerDateAndTimeDeserialize;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonFormat.Shape;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Builder
@JsonInclude(JsonInclude.Include.NON_EMPTY)
public class FileStatusModel {
	@NotEmpty
	private String filename;
	@NotEmpty
	private String uniquefilename;
	@NotEmpty
	private String filesize;
	//@NotNull
	//@Temporal(TemporalType.TIME)
	//@JsonFormat(pattern="yyyy-MM-dd HH:mm:ss")
	//@JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
	//@JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss",shape=Shape.STRING)
	//@Past(message="wrong")
	//@ValiClientId
	@JsonDeserialize(using=CustomerDateAndTimeDeserialize.class)
	private Date uploadts;
	
	

}
