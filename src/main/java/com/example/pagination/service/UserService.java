package com.example.pagination.service;

import com.example.pagination.dto.PaginationResponse;
import com.example.pagination.exception.InvalidPaginationParameterException;
import com.example.pagination.integration.UsersIntegration;
import com.example.pagination.model.User;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;

@Service
@AllArgsConstructor
public class UserService {

	private final UsersIntegration usersIntegration;

	public PaginationResponse<User> getUsersPaginated(int page, int size, String name) {
		validatePaginationParameters(page, size);

		List<User> allUsers = usersIntegration.getAllUsers();
		List<User> filteredUsers = filterUsersByName(allUsers, name);

		int startIndex = (page - 1) * size;
		int endIndex = Math.min(startIndex + size, filteredUsers.size());

		if (startIndex >= filteredUsers.size()) {
			return new PaginationResponse<>(page, size, filteredUsers.size(), 0, Collections.emptyList());
		}

		List<User> paginatedUsers = filteredUsers.subList(startIndex, endIndex);
		int totalPages = (int) Math.ceil((double) filteredUsers.size() / size);

		return new PaginationResponse<>(page, size, filteredUsers.size(), totalPages, paginatedUsers);
	}

	private List<User> filterUsersByName(List<User> users, String name) {
		if (name == null || name.trim().isEmpty()) {
			return users;
		}

		String lowerCaseName = name.toLowerCase().trim();
		return users.stream()
				.filter(user ->
						(user.getFirstName() != null && user.getFirstName().toLowerCase().contains(lowerCaseName)) ||
								(user.getLastName() != null && user.getLastName().toLowerCase().contains(lowerCaseName))
				)
				.collect(Collectors.toList());
	}

	private void validatePaginationParameters(int page, int size) {
		if (page <= 0) throw new InvalidPaginationParameterException("Page must be greater than 0");
		if (size <= 0) throw new InvalidPaginationParameterException("Size must be greater than 0");
	}
}
