package com.crudoperation.entity;

import java.io.Serializable;
import java.util.Date;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Table;

import org.hibernate.annotations.GenericGenerator;
import org.hibernate.annotations.Parameter;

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
@Entity
//@Validated
@Table(name = "file_tbl")
public class FileEntity implements Serializable{

    
    /**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	@Id

	@GeneratedValue(strategy =GenerationType.SEQUENCE,generator="serialnum_sequence")
	@GenericGenerator(name="serialnum_sequence",strategy = "com.crudoperation.entity.StringPrefixedSequenceGenerator",parameters= {
			
			@Parameter(name=StringPrefixedSequenceGenerator.INCREMENT_PARAM,value="1"),
			//@Parameter(name=StringPrefixedSequenceGenerator.VALUE_PREFIX_PARAMETER,value="Employee_"),
			@Parameter(name=StringPrefixedSequenceGenerator.NUMBER_FORMAT_PARAMETER,value="%d")
			
			
	})
	private String filecorrelationid;
	private String filename;
	private Date uploadts;
	private String uniquefilename;
	private String filesize;
	private String channelname;
	private String pcid;
	private String filestatus;
	private String planlist;
	private Integer datatransferid;
	private Integer client_id;
	

}
