package com.springboot.demo;

public class Candidate {
private int cid;
private String cname;
private int mark1, mark2, mark3, mark4, mark5;


public int getCid() { return cid; }
public void setCid(int cid) { this.cid = cid; }


public String getCname() { return cname; }
public void setCname(String cname) { this.cname = cname; }


public int getMark1() { return mark1; }
public void setMark1(int mark1) { this.mark1 = mark1; }


public int getMark2() { return mark2; }
public void setMark2(int mark2) { this.mark2 = mark2; }


public int getMark3() { return mark3; }
public void setMark3(int mark3) { this.mark3 = mark3; }


public int getMark4() { return mark4; }
public void setMark4(int mark4) { this.mark4 = mark4; }


public int getMark5() { return mark5; }
public void setMark5(int mark5) { this.mark5 = mark5; }


@Override
public String toString() {
return "Candidate [cid=" + cid + ", cname=" + cname + ", marks=[" + mark1 + ", " + mark2 + ", " + mark3 + ", " + mark4 + ", " + mark5 + "]]";
}
}