package com.deliver.task4.command;

import com.deliver.task4.command.impl.*;

    public enum CommandType {
        ADD_USER(new AddUserCommand()),
        LOGIN(new LoginCommand()),
        LOGOUT(new LogoutCommand()),
        DEFAULT(new DefaultCommand()),
        REGISTRATION(new RegistrationCommand());

        Command command;

        CommandType(Command command) {
            this.command = command;
        }

        public static Command define(String commandStr){
            CommandType current = CommandType.valueOf(commandStr.toUpperCase());
            return current.command;
        }
    }
