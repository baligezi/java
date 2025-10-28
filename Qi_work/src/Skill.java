import java.util.Random;
public class Skill {
    //写个角色class和技能class, 角色拥有技能, 血量. 技能有个damage函数, 传入一个角色, 减少角色10点血量
    private String skillName;
    public Skill() {
    }
    public Skill(String skillName) {
        this.skillName = skillName;
    }
    public String getSkillName() {
        return skillName;
    }
    public void setSkillName(String skillName) {
        this.skillName = skillName;
    }

    int part = 0;//Character Part,0是w,1是拉普兰德
    public void damage(Character character) {
        Random r = new Random();
        String CRTT = "\u001B[35m(漂亮的暴击)";//显示是否暴击
        String lskills[] = {"日晷", "狼魂", "慵怠者悲鸣", "逐猎狂飙", "终幕·浩劫"};
        String wskills[] = {"红桃K", "惊吓盒子", "D12", "定点清算", "饱和复仇", "爆裂黎明"};
        String[] damages = {"一般", "不错", "极佳"};
        int xg = 0;
        double moredamage = 0;



        if (part == 0 && character.getHP() != 0) {
            int Rskillprobably = r.nextInt(0, 101);
            int rskill1 = 0;
            if (Rskillprobably <= 20) {
                rskill1 = 0;
            } else if (Rskillprobably > 20 && Rskillprobably <= 40) {
                rskill1 = 1;
            } else  if (Rskillprobably > 40 && Rskillprobably <= 60) {
                rskill1 = 2;
            } else if (Rskillprobably > 60 && Rskillprobably <= 80) {
                rskill1 = 3;
            } else if(Rskillprobably > 80 && Rskillprobably <= 90) {
                rskill1 = 4;
            } else if(Rskillprobably > 90 && Rskillprobably <= 100) {
                rskill1 = 5;
            }

            int CRT = r.nextInt(0, 101);//Critical Rate


            if (rskill1 == 0) {
                moredamage = 0;
            } else if (rskill1 == 1) {
                moredamage = 0;
            } else if (rskill1 == 2) {
                moredamage = 1;
            } else if (rskill1 == 3) {
                moredamage = 3;
            } else  if (rskill1 == 4) {
                moredamage = 3;
                CRT = CRT - 10;
            } else if (rskill1 == 5) {
                moredamage = 10;
                CRT = CRT - 12;
            }
            double redamage = r.nextInt(4, 15) + moredamage;//real damage


            if (CRT <= 30) {
                //30%的概率暴击
                redamage = redamage * 2;
            }
            if (redamage <= 5) {
                xg = 0;//一般
            } else if (redamage > 5 && redamage <= 12) {
                xg = 1;//不错
            } else {
                xg = 2;//极佳
            }


            double AHP = character.getHP() - redamage;//After Health Potion
            if (AHP <= 0) {
                AHP = 0;
            }
            character.setHP(AHP);
            if (CRT <= 30) {
                System.out.printf("\u001B[32;1mW对拉普兰德使用了【\u001B[34m%s\u001B[32m】效果%s,造成\u001B[31m%s\u001B[32m点伤害,拉普兰德剩下\u001B[31m%s%s\u001B[0m", wskills[rskill1], damages[xg], redamage, AHP, CRTT);
                System.out.println(" ");
            }else{
                System.out.printf("\u001B[32;1mW对拉普兰德使用了【\u001B[34m%s\u001B[32m】效果%s,造成\u001B[31m%s\u001B[32m点伤害,拉普兰德剩下\u001B[31m%s\u001B[0m", wskills[rskill1], damages[xg], redamage, AHP);
                System.out.println(" ");
            }

//------------------------------------------------------------------------------------------------------------------------------------------------------------------------------


        } else if (part == 1 && character.getHP() != 0) {
            int rskill2 = 0;//random skill2
            int Rskillprobably = 0;
            int CRT = 0;
            double redamage = 0;
            for (int i = 0; i < 1; i++) {
                Rskillprobably = r.nextInt(0, 101);
                if (Rskillprobably <= 20) {
                    rskill2 = 0;
                } else if (Rskillprobably > 20 && Rskillprobably <= 40) {
                    rskill2 = 1;
                } else  if (Rskillprobably > 40 && Rskillprobably <= 60) {
                    rskill2 = 2;
                } else if (Rskillprobably > 60 && Rskillprobably <= 80) {
                    rskill2 = 3;
                } else if(Rskillprobably > 80 && Rskillprobably <= 100) {
                    rskill2 = 4;
                }


                CRT = r.nextInt(0, 101);//Critical Rate
                if (rskill2 == 0) {
                    moredamage = 2;
                } else if (rskill2 == 1) {
                    moredamage = 3;
                } else if (rskill2 == 2) {
                    moredamage = 3;
                } else if (rskill2 == 3) {
                    moredamage = 4;
                } else  if (rskill2 == 4) {
                    moredamage = 6;
                    CRT = CRT + 8;
                    i--;
                    redamage = redamage + r.nextInt(1, 18) + moredamage;//real damage
                    System.out.println("\u001B[34;1m重投!(当前伤害为" + redamage + ")\u001B[0m");
                    continue;
                }

                redamage = redamage + r.nextInt(1, 18) + moredamage;//real damage
            }




            if (CRT <= 25) {
                //25%的概率暴击
                redamage = redamage * 1.5;
            }


                if (redamage <= 6) {
                    xg = 0;//一般
                } else if (redamage > 6 && redamage <= 12) {
                    xg = 1;//不错
                } else{
                    xg = 2;//极佳
                }


                double AHP = character.getHP() - redamage;
                if (AHP <= 0) {
                    AHP = 0;
                }
                character.setHP(AHP);
                if (CRT <= 35) {
                    System.out.printf("\u001B[32;1m拉普兰德对W使用了【\u001B[34m%s\u001B[32m】效果%s,造成\u001B[31m%s\u001B[32m点伤害,W剩下\u001B[31m%s%s\u001B[0m", lskills[rskill2], damages[xg], redamage, AHP, CRTT);
                    System.out.println(" ");
                }else{
                    System.out.printf("\u001B[32;1m拉普兰德对W使用了【\u001B[34m%s\u001B[32m】效果%s,造成\u001B[31m%s\u001B[32m点伤害,W剩下\u001B[31m%s\u001B[0m", lskills[rskill2], damages[xg], redamage, AHP);
                    System.out.println(" ");
                }
            }
        }
    }