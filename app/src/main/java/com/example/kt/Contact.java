package com.example.kt;

import org.json.JSONException;
import org.json.JSONObject;

public class Contact {
    private String name;
    private String phone;
    private String email;

    public Contact(String name, String phone, String email) {
        this.name = name;
        this.phone = phone;
        this.email = email;
    }

    public String getName() { return name; }
    public String getPhone() { return phone; }
    public String getEmail() { return email; }

    public JSONObject toJson() {
        JSONObject obj = new JSONObject();
        try {
            obj.put("name", name);
            obj.put("phone", phone);
            obj.put("email", email);
        } catch (JSONException e) {
            e.printStackTrace();
        }
        return obj;
    }

    public static Contact fromJson(JSONObject obj) throws JSONException {
        return new Contact(
                obj.getString("name"),
                obj.getString("phone"),
                obj.getString("email")
        );
    }
}