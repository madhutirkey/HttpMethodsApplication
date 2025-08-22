package com.crudoperation.model;

import java.util.List;

import javax.validation.Valid;
import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotEmpty;
import javax.validation.constraints.NotNull;
import javax.validation.constraints.Pattern;

import com.crudoperation.annotation.ValiClientId;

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
public class FileStatusListModel {
   @Valid
   public List<FileStatusModel> filelist;
   @NotEmpty
   private String channelname;
   @NotEmpty
   private String pcid;
   @NotEmpty
   private String filestatus;
   @NotEmpty
   private String planlist;
   //@NotNull
   //@Pattern(regexp="[0-9]+", message="the value must be positive integer")
   //@ValiClientId
   public Integer clientId;
}
