package com.dskim.map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.rest.core.annotation.HandleBeforeCreate;
import org.springframework.data.rest.core.annotation.HandleBeforeSave;
import org.springframework.data.rest.core.annotation.RepositoryEventHandler;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;

@Component
@RepositoryEventHandler({SearchHistory.class, FavoritePlace.class})
public class SpringDataRestEventHandler {

	private final UserAccountRepository userAccountRepository;

	@Autowired
	public SpringDataRestEventHandler(UserAccountRepository userAccountRepository) {
		this.userAccountRepository = userAccountRepository;
	}

	// 로그인한 사용자 정보를 SecurityContext에서 꺼내오는 공통 로직
	private UserAccount currentUserAccount() {
		String name = SecurityContextHolder.getContext().getAuthentication().getName();
		UserAccount userAccount = this.userAccountRepository.findByName(name);
		if (userAccount == null) {
			UserAccount newUserAccount = new UserAccount();
			newUserAccount.setName(name);
			newUserAccount.setRoles(new String[]{"ADMIN"});
			userAccount = this.userAccountRepository.save(newUserAccount);
		}
		return userAccount;
	}

	@HandleBeforeCreate
	@HandleBeforeSave
	public void applyUserInformationUsingSecurityContext(SearchHistory searchHistory) {
		searchHistory.setUserAccount(currentUserAccount());
	}

	@HandleBeforeCreate
	@HandleBeforeSave
	public void applyUserInformationUsingSecurityContext(FavoritePlace favoritePlace) {
		favoritePlace.setUserAccount(currentUserAccount());
	}
}