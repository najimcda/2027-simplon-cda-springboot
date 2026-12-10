package fr.simplon.domedespuys.config.voter;

import fr.simplon.domedespuys.entities.User;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Component;

@Component("userVoter")
public class UserVoter {

    public boolean canEdit(String userId, Authentication authentication) {
        return authentication.getPrincipal() instanceof User currentUser
                && currentUser.getId().toString().equals(userId);
    }

}