package com.example.thymeleafsample.controller;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import com.example.thymeleafsample.entity.Member;

@Controller
public class ThymeleafController {
  
  @GetMapping( "/show" )
  public String showView( Model model ) {
    return "main";
  }
  
  @GetMapping( "/show2" )
  public String showView2( Model model ) {
    
    model.addAttribute( "name", "太郎" );
    
    Member member = new Member( 1, "会員01" );
    model.addAttribute( "mb", member );
    
    Member member1 = new Member( 10, "田中" );
    Member member2 = new Member( 20, "鈴木" );
    
    // List(String)
    List<String> directionList = new ArrayList<>();
    directionList.add( "東" );
    directionList.add( "西" );
    directionList.add( "南" );
    directionList.add( "北" );
    directionList.add( "東" );
    model.addAttribute( "list", directionList );
    
    // Map
    Map<String,Member> memberMap = new HashMap<>();
    memberMap.put( "tanaka", member1 );
    memberMap.put( "suzuki", member2 );
    model.addAttribute( "map", memberMap );
    
    // List(Member)
    List<Member> memberList = new ArrayList<>();
    memberList.add( member1 );
    memberList.add( member2 );
    model.addAttribute( "members", memberList );
    
    return "main";
  }

}
