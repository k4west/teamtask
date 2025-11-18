import HomePage from '../pages/HomePage';
import UsersPage from '../pages/UsersPage';
import ClassesPage from '../pages/ClassesPage';
import TasksPage from '../pages/TasksPage';

const routes = [
  {
    path: '/',
    element: <HomePage />,
  },
  {
    path: '/users',
    element: <UsersPage />,
  },
  {
    path: '/classes',
    element: <ClassesPage />,
  },
  {
    path: '/tasks',
    element: <TasksPage />,
  },
];

export default routes;
