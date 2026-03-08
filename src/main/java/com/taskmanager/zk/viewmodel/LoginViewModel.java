package com.taskmanager.zk.viewmodel;

import com.taskmanager.zk.service.ApiService;
import org.zkoss.bind.annotation.Command;
import org.zkoss.bind.annotation.Init;
import org.zkoss.bind.annotation.NotifyChange;
import org.zkoss.zk.ui.Executions;
import org.zkoss.zk.ui.select.annotation.VariableResolver;
import org.zkoss.zk.ui.select.annotation.WireVariable;
import org.zkoss.zul.Messagebox;

@VariableResolver(org.zkoss.zkplus.spring.DelegatingVariableResolver.class)
public class LoginViewModel {
    
    @WireVariable
    private ApiService apiService;
    
    private String email;
    private String password;
    private String name;
    private boolean isLogin = true;

    @Init
    public void init() {
    }

    @Command
    @NotifyChange("isLogin")
    public void toggleMode() {
        isLogin = !isLogin;
    }

    @Command
    public void submit() {
        try {
            if (isLogin) {
                apiService.login(email, password);
            } else {
                apiService.register(name, email, password);
            }
            Executions.sendRedirect("dashboard.zul");
        } catch (Exception e) {
            Messagebox.show("Authentication failed: " + e.getMessage(), "Error", Messagebox.OK, Messagebox.ERROR);
        }
    }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
    public String getPassword() { return password; }
    public void setPassword(String password) { this.password = password; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public boolean isLogin() { return isLogin; }
}
