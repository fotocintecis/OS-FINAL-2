
/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ur_os;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/**
 *
 * @author prestamour
 */
public class SJF_P extends Scheduler{

    
    SJF_P(OS os){
        super(os);

    }
    
    @Override
    public void newProcess(boolean cpuEmpty){
        if(!cpuEmpty){
            os.interrupt(InterruptType.SCHEDULER_CPU_TO_RQ, null);
        }
    }

    @Override
    public void IOReturningProcess(boolean cpuEmpty){
        if(!cpuEmpty){
            os.interrupt(InterruptType.SCHEDULER_CPU_TO_RQ, null);
        }
    }
    
   
    @Override
    public void getNext(boolean cpuEmpty) {
        if(!processes.isEmpty() && cpuEmpty){
            Process candidate = processes.peek();
            for(Process p : processes){
                int remain = p.getRemainingTimeInCurrentBurst();
                int candRemain = candidate.getRemainingTimeInCurrentBurst();
                if(remain < candRemain){
                    candidate = p;
                }else if(remain == candRemain){
                    candidate = tieBreaker(candidate, p);
                }
            }

            processes.remove(candidate);
            os.interrupt(InterruptType.SCHEDULER_RQ_TO_CPU, candidate);
            addContextSwitch();
        }
     }
 
}