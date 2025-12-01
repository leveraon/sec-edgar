/**
 * 
 */
package com.leveraon.app.sec.edgar.model;

import java.util.Map;

import lombok.Data;

/**
 * 
 */
@Data
public class EdgarSubmission {
	private String name;
	private String cik;
	private Map<String, Object> filings;
}
