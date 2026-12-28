import request from '@/utils/request';
import { AxiosPromise } from 'axios';
import { InputTaskVO, InputTaskForm, InputTaskQuery } from '@/api/three/inputTask/types';

/**
 * 查询三录入-检查任务列表
 * @param query
 * @returns {*}
 */

export const listInputTask = (query?: InputTaskQuery): AxiosPromise<InputTaskVO[]> => {
  return request({
    url: '/three/inputTask/list',
    method: 'get',
    params: query
  });
};

/**
 * 查询三录入-检查任务详细
 * @param id
 */
export const getInputTask = (id: string | number): AxiosPromise<InputTaskVO> => {
  return request({
    url: '/three/inputTask/' + id,
    method: 'get'
  });
};

/**
 * 新增三录入-检查任务
 * @param data
 */
export const addInputTask = (data: InputTaskForm) => {
  return request({
    url: '/three/inputTask',
    method: 'post',
    data: data
  });
};

/**
 * 修改三录入-检查任务
 * @param data
 */
export const updateInputTask = (data: InputTaskForm) => {
  return request({
    url: '/three/inputTask',
    method: 'put',
    data: data
  });
};

/**
 * 删除三录入-检查任务
 * @param id
 */
export const delInputTask = (id: string | number | Array<string | number>) => {
  return request({
    url: '/three/inputTask/' + id,
    method: 'delete'
  });
};
