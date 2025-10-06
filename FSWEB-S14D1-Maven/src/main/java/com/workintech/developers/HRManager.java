package com.workintech.developers;

public class HRManager extends Employee {

    private JuniorDeveloper[] juniorDevelopers;
    private MidDeveloper[] midDevelopers;
    private SeniorDeveloper[] seniorDevelopers;

    public HRManager(int id , String name , int salary){
        super(id , name , salary);

        juniorDevelopers = new JuniorDeveloper[5];
        midDevelopers = new MidDeveloper[6];
        seniorDevelopers = new SeniorDeveloper[7];
    }
    @Override
    public void work(){
        System.out.println("HRM starts coding");
        setSalary(getSalary()+4000);
    }

    public void addEmployee(JuniorDeveloper dev){
     for(int i=0; i<juniorDevelopers.length; i++){
         if(juniorDevelopers[i]==null){
             juniorDevelopers[i] = dev;
             return;
         }
     }
     System.out.println("junior da bos yer kalmamistir");
    }

    public void addEmployee(MidDeveloper dev){
        for(int i=0; i<midDevelopers.length; i++){
            if(midDevelopers[i]==null){
                midDevelopers[i] = dev;
                return;
            }
        }
        System.out.println("mid de bos yer kalmamistir");
    }

    public void addEmployee(SeniorDeveloper dev){
        for(int i=0; i<seniorDevelopers.length; i++){
            if(seniorDevelopers[i]==null){
                seniorDevelopers[i] = dev;
                return;
            }
        }
        System.out.println("senior da bos yer kalmamistir");
    }

    }

