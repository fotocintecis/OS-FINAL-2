/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ur_os;

import java.util.ArrayList;
import java.util.Arrays;


/**
 *
 * @author prestamour
 */
public class PriorityQueue extends Scheduler{

    int currentScheduler;
    
    private ArrayList<Scheduler> schedulers;
    
    PriorityQueue(OS os){
        super(os);
        currentScheduler = -1;
        schedulers = new ArrayList();
    }
    
    PriorityQueue(OS os, Scheduler... s){ //Received multiple arrays
        this(os);
        schedulers.addAll(Arrays.asList(s));
        if(s.length > 0)
            currentScheduler = 0;
    }


    @Override
    public void addProcess(Process p){
       int idx = p.getPriority();
       if(idx < 0) idx = 0;
       if(idx >= schedulers.size()) idx = schedulers.size()-1;

       Process running = os.getProcessInCPU();
       if(running != null && p.getPriority() < running.getPriority()){
           os.interrupt(InterruptType.SCHEDULER_CPU_TO_RQ, null);
       }

       p.setState(ProcessState.READY);
       p.setCurrentScheduler(idx);
       schedulers.get(idx).addProcess(p);
    }

    void defineCurrentScheduler(){
        currentScheduler = -1;
        for(int i=0;i<schedulers.size();i++){
            if(!schedulers.get(i).isEmpty()){
                currentScheduler = i;
                break;
            }
        }
    }
    
   
    @Override
    public void getNext(boolean cpuEmpty) {
        if(cpuEmpty){
            defineCurrentScheduler();
            if(currentScheduler != -1){
                schedulers.get(currentScheduler).getNext(true);
            }
        }else{
            Process running = os.getProcessInCPU();
            int runningPriority = running.getPriority();

            int higher = -1;
            for(int i=0;i<runningPriority;i++){
                if(!schedulers.get(i).isEmpty()){
                    higher = i;
                    break;
                }
            }

            if(higher != -1){
                Process next = schedulers.get(higher).processes.remove();
                os.interrupt(InterruptType.SCHEDULER_CPU_TO_RQ, next);
                currentScheduler = higher;
            }else{
                currentScheduler = runningPriority;
                schedulers.get(currentScheduler).getNext(false);
            }
        }
    }
    
    @Override
    public void newProcess(boolean cpuEmpty) {} //Non-preemtive in this event

    @Override
    public void IOReturningProcess(boolean cpuEmpty) {} //Non-preemtive in this event
    
}
