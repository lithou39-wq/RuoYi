import request from '@/utils/request';
import { AxiosPromise } from 'axios';
import { InputTaskCheckItemVO, InputTaskCheckItemForm, InputTaskCheckItemQuery } from '@/api/three/inputTaskCheckItem/types';

/**
 * 查询三录入-检查项信息列表
 * @param query
 * @returns {*}
 */

export const listInputTaskCheckItem = (query?: InputTaskCheckItemQuery): AxiosPromise<InputTaskCheckItemVO[]> => {
  return request({
    url: '/three/inputTaskCheckItem/list',
    method: 'get',
    params: query
  });
};

/**
 * 查询三录入-检查项信息详细
 * @param id
 */
export const getInputTaskCheckItem = (id: string | number): AxiosPromise<InputTaskCheckItemVO> => {
  return request({
    url: '/three/inputTaskCheckItem/' + id,
    method: 'get'
  });
};

/**
 * 新增三录入-检查项信息
 * @param data
 */
export const addInputTaskCheckItem = (data: InputTaskCheckItemForm) => {
  return request({
    url: '/three/inputTaskCheckItem',
    method: 'post',
    data: data
  });
};

/**
 * 修改三录入-检查项信息
 * @param data
 */
export const updateInputTaskCheckItem = (data: InputTaskCheckItemForm) => {
  return request({
    url: '/three/inputTaskCheckItem',
    method: 'put',
    data: data
  });
};

/**
 * 删除三录入-检查项信息
 * @param id
 */
export const delInputTaskCheckItem = (id: string | number | Array<string | number>) => {
  return request({
    url: '/three/inputTaskCheckItem/' + id,
    method: 'delete'
  });
};
