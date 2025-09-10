/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ur_os;

/**
 *
 * @author prestamour
 */
public class SJF_NP extends Scheduler{

    
    SJF_NP(OS os){
        super(os);
    }


    @Override
    public void getNext(boolean cpuEmpty) {
        if(cpuEmpty && !processes.isEmpty()){
            Process shortest = processes.getFirst();
            for(Process p : processes){
                if(p.getRemainingTimeInCurrentBurst() < shortest.getRemainingTimeInCurrentBurst()){
                    shortest = p;
                }else if(p.getRemainingTimeInCurrentBurst() == shortest.getRemainingTimeInCurrentBurst()){
                    shortest = tieBreaker(p, shortest);
                }
            }
            processes.remove(shortest);
            os.interrupt(InterruptType.SCHEDULER_RQ_TO_CPU, shortest);
        }

    }
    
    @Override
    public void newProcess(boolean cpuEmpty) {} //Non-preemtive

    @Override
    public void IOReturningProcess(boolean cpuEmpty) {} //Non-preemtive
    
}
