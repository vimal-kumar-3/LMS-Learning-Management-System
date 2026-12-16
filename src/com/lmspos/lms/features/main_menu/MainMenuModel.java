package com.lmspos.lms.features.main_menu;

import com.lmspos.lms.util.Session;

public class MainMenuModel {
    public String roleOfCurrentUser() { return Session.get().role; }
    public void logout() { Session.logout(); }
}
