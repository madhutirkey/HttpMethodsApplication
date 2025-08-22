package com.crudoperation.model;

import java.util.List;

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
public class FileResponseListModel {
	private Integer datatransferid;
	private String message;
	private List<FileResponseModel> fileIdsList;

}
