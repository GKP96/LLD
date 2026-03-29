package LLD.design_patterns.BehaviouralPatterns.mediator_pattern;

import java.util.ArrayList;
import java.util.List;

interface ChatMediator{
    void sendMessage(String msg,ChatUser user);
    void addUser(ChatUser user);
}

class ChatRoom implements ChatMediator{
    private List<ChatUser> users;

    public ChatRoom(){
        this.users = new ArrayList<>();
    }


    @Override
    public void sendMessage(String msg, ChatUser sender) {
        for(ChatUser user: users){
            if(user!=sender){
                user.recieveMessage(msg,sender);
            }
        }
    }

    @Override
    public void addUser(ChatUser user) {
        users.add(user);
    }
}


class ChatUser{
    private String name;
    private ChatMediator chatMediator;

    public ChatUser(String name,ChatMediator chatMediator){
        this.name = name;
        this.chatMediator = chatMediator;
    }

    public void sendMessage(String msg){
        System.out.println(this.name + " Sending a msg " + msg);
        chatMediator.sendMessage(msg,this);
    }

    public String getName(){
        return name;
    }

    public void recieveMessage(String msg, ChatUser sender){
        System.out.println(this.name + " received message: '" + msg + "' from " + sender.getName());
    }
}


public class WithMediatorPattern {
    public static void main(String[] args) {
       ChatMediator chatMediator = new ChatRoom();
       ChatUser user1 = new ChatUser("Gautam", chatMediator);
       ChatUser user2 = new ChatUser("Prajakta", chatMediator);
       ChatUser user3 = new ChatUser("Nikhil", chatMediator);
       
       chatMediator.addUser(user3);
       chatMediator.addUser(user2);
       chatMediator.addUser(user1);

       user1.sendMessage("Hi Everyone");
    }
}
