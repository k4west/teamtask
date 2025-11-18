import React, { useEffect, useState } from 'react';
import apiClient from '../api/client';

function TasksPage() {
  const [tasks, setTasks] = useState([]);

  useEffect(() => {
    apiClient.get('/tasks').then((response) => setTasks(response.data)).catch(() => {
      setTasks([]);
    });
  }, []);

  return (
    <div className="card">
      <h2>과제 및 업무</h2>
      {tasks.length === 0 ? (
        <p>API 연동 후 과제 목록을 확인할 수 있습니다.</p>
      ) : (
        <ul>
          {tasks.map((task) => (
            <li key={task.id}>
              {task.title} ({task.status}) - {task.dueDate}
            </li>
          ))}
        </ul>
      )}
    </div>
  );
}

export default TasksPage;
