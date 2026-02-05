import java.time.LocalDate;
import java.util.*;

enum TaskType {
    DRINK_WATER,
    EXERCISE,
    MEDITATION
}

class DailyTask {
    private TaskType taskType;
    private boolean completed;
    private LocalDate date;

    public DailyTask(TaskType taskType, LocalDate date) {
        this.taskType = taskType;
        this.date = date;
        this.completed = false;
    }

    public boolean isCompleted() {
        return completed;
    }

    public void completeTask() {
        this.completed = true;
    }

    public TaskType getTaskType() {
        return taskType;
    }
}

class RewardService {

    private Map<Long, List<DailyTask>> userTasks = new HashMap<>();
    private Map<Long, Boolean> rewardCollectedToday = new HashMap<>();

    public void createDailyTasks(Long userId) {
        List<DailyTask> tasks = List.of(
                new DailyTask(TaskType.DRINK_WATER, LocalDate.now()),
                new DailyTask(TaskType.EXERCISE, LocalDate.now()),
                new DailyTask(TaskType.MEDITATION, LocalDate.now())
        );
        userTasks.put(userId, new ArrayList<>(tasks));
    }

    public void completeTask(Long userId, TaskType type) {
        userTasks.get(userId)
                 .stream()
                 .filter(t -> t.getTaskType() == type)
                 .findFirst()
                 .ifPresent(DailyTask::completeTask);
    }

    public boolean isCollectEnabled(Long userId) {
        return userTasks.get(userId)
                        .stream()
                        .allMatch(DailyTask::isCompleted);
    }

    public int collectReward(Long userId) {
        if (rewardCollectedToday.containsKey(userId)) {
            throw new IllegalStateException("Reward already collected today");
        }

        if (!isCollectEnabled(userId)) {
            throw new IllegalStateException("Complete all tasks first");
        }

        int reward = new Random().nextInt(4) + 2; // ₹2–₹5
        rewardCollectedToday.put(userId, true);
        return reward;
    }
}
