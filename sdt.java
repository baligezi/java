
public class sdt {

    public static void main(String[] args) {
        sd[] ss = new sd[3];
        sd stu1 = new sd("维什戴尔", 1, 19);
        sd stu2 = new sd("W", 2, 19);
        //sd stu3 = new sd("拉普兰德", 3, 19);
        ss[0] = stu1;
        ss[1] = stu2;
        //ss[2] = stu3;
        sd stu4 = new sd("荒芜拉普兰德", 4, 19);
        //1.数组已经存满只能创建一个新的数组，新数组的长度=老数组+1
        //唯一性判断
        //已存在不用添加//不存在就可以把学生对象添加进数组
        boolean flag = sb(ss, stu4.getId());
        if (flag) {
            System.out.println("\u001B[34m已存在请改id添加捏\u001B[0m");
        } else {
            int count = Count(ss);
            wife(ss, ss.length);
            if (count == ss.length) {
                //已存满
                sd[] newss = getArr(ss); //newss.length = null
                newss[newss.length - 1] = stu4;
                System.out.println("\u001B[34mnewss的数组有:");
                for (int i = 0; i < newss.length; i++) {
                    sd stu = newss[i];
                    System.out.println("\u001B[34m" + stu.getName() + "," + stu.getId() + "," + stu.getAge() + "\u001B[0m");
                }
            } else {
                //未存满
                //[stu1,stu2,null]
                //getCount获取到的是2，表示数组当中已经有了2个元素
                //还有一层意思：如果下一次要添加数据，就是添加到2索引的位置
                int ssa = wdnmd(ss);
                ss[ssa] = stu4;
                System.out.println("\u001B[34mss的数组有:");
                for (int i = 0; i < ss.length; i++) {
                    sd stu = ss[i];
                    if (ss[i] != null) {
                        System.out.println("\u001B[34m" + stu.getName() + "," + stu.getId() + "," + stu.getAge() + "\u001B[0m");
                    }
                }
            }
        }
        int dex = dex(ss, 1);
        System.out.println("位置在" + dex);
    }
    //创建一个新的数组，长度＝老数组的长度+1
    //然后把老数组的元素，拷贝到新数组当中

    public static sd[] getArr(sd[] ss) {
        sd[] newss = new sd[ss.length + 1];
        for (int i = 0; i < ss.length; i++) {
            newss[i] = ss[i];
        }
        return newss;
    }

    public static int wdnmd(sd[] ss) {
        for (int i = 0; i < ss.length; i++) {
            if (ss[i] == null) {
                return i;
            }
        }
        return -1;
    }

    public static int Count(sd[] ss) {
        int count = 0;
        for (int i = 0; i < ss.length; i++) {
            if (ss[i] != null) {
                count++;
            }
        }
        return count; //计算数组是否存满
    }

    public static boolean sb(sd[] ss, int id) {
        for (int i = 0; i < ss.length; i++) {
            sd stu = ss[i];
            if (stu != null) {
                int sid = stu.getId();
                if (sid == id) {
                    return true; //遍历id是否重复
                }
            }
        }
        return false;
    }

    //额外扩展
    public static int dex(sd[] ss, int id) {
        for (int i = 0; i < ss.length; i++) {
            sd stu = ss[i];
            if (stu != null) {
                int sid = stu.getId();
                if (sid == id) {
                    return i;
                }
            }
        }
        return -1;
    }

    public static String wife(sd[] ss, int id) {
        for (int i = 0; i < ss.length; i++) {
            sd stu = ss[i];
            if (stu.getId() == 2) {
                stu.setName("w是我老婆");
                return stu.getName();
            }
        }
        return "";
    }
}
