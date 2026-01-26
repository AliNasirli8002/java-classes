package assignment5;

import java.util.ArrayList;

public class TaskManager{
    private ArrayList<Task> tasks = new ArrayList<>();
    private Integer nextId = 1;

    public void addTask(String title, String description){
        Task task = new Task(nextId, title, description, false);
        tasks.add(task);
    }

    public void removeTask(Integer id){
        if (tasks == null){
            return;
        }
        for (int i = 0; i < tasks.size(); i++){
            Task task = tasks.get(i);
            if (task.getId().equals(id)){
                tasks.remove(i);
                break;
            }
        }
    }

    public void updateTask(int id, String newTitle, String newDescription, Boolean completed){
        Task task = getTask(id);
        if (task != null){
            task.setTitle(newTitle);
            task.setDescription(newDescription);
            task.setCompleted(completed);
        } 
    }

    public void markAsCompleted(Integer id){
        Task task = getTask(id);
        if (task != null){
            task.markAsCompleted();
        }
    }

    public Task search(String keyword){
        if (keyword == null || keyword.isBlank()){
            System.out.println("INCORRECT KEYWORD");
            return null;
        }
        for (Task task : tasks){
            String t = task.getTitle();
            String d = task.getDescription();
            if ((t != null && t.contains(keyword)) || (d != null && d.contains(keyword))){
                return task;
            }
        }
        System.out.println("NO TASK FOUND");
        return null;
    }

    public void getAllTasks(){
        for (Task task : tasks){
            task.taskToString();
        }
    }

    public void clearAll(){
        tasks.clear();
    }

    public Task getTask(Integer id){
        for (Task task : tasks){
            if (task.getId().equals(id)){
                return task;
            }
        }
        return null;
    }
}