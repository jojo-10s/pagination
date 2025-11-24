package com.example.pagination.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import com.example.pagination.model.User;

import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ExternalApiResponse {
	@JsonProperty("users")
	private List<User> users;

	private Integer total;
	private Integer skip;
	private Integer limit;
}
