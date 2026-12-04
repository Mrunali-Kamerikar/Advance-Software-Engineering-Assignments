package com.admission.counselling;

import com.admission.core.Application;
import java.util.ArrayList;
import java.util.List;

/**
 * Manages seat allocation during counselling.
 */
public class SeatAllocation {
    private String allocationId;
    private String counsellingSessionId;
    private List<AllocatedSeat> allocatedSeats;
    private AllocationStatus status;

    public enum AllocationStatus {
        PENDING, IN_PROGRESS, COMPLETED, CANCELLED
    }

    public SeatAllocation(String counsellingSessionId) {
        this.allocationId = java.util.UUID.randomUUID().toString();
        this.counsellingSessionId = counsellingSessionId;
        this.allocatedSeats = new ArrayList<>();
        this.status = AllocationStatus.PENDING;
    }

    public boolean allocateSeat(Application application, int rank) {
        if (status == AllocationStatus.IN_PROGRESS) {
            AllocatedSeat seat = new AllocatedSeat(
                application.getApplicationId(),
                application.getStudent().getStudentId(),
                application.getCourse().getCourseId(),
                rank
            );
            allocatedSeats.add(seat);
            return true;
        }
        return false;
    }

    public void startAllocation() {
        this.status = AllocationStatus.IN_PROGRESS;
    }

    public void completeAllocation() {
        this.status = AllocationStatus.COMPLETED;
    }

    public List<AllocatedSeat> getAllocatedSeats() {
        return new ArrayList<>(allocatedSeats);
    }

    // Getters
    public String getAllocationId() { return allocationId; }
    public String getCounsellingSessionId() { return counsellingSessionId; }
    public AllocationStatus getStatus() { return status; }

    @Override
    public String toString() {
        return "SeatAllocation{" +
                "allocationId='" + allocationId + '\'' +
                ", counsellingSessionId='" + counsellingSessionId + '\'' +
                ", allocatedSeats=" + allocatedSeats.size() +
                ", status=" + status +
                '}';
    }
}