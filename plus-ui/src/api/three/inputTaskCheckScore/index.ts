import request from '@/utils/request';
import { AxiosPromise } from 'axios';
import { InputTaskCheckScoreVO, InputTaskCheckScoreForm, InputTaskCheckScoreQuery } from '@/api/three/inputTaskCheckScore/types';

/**
 * 查询三录入-检查项评分细则信息列表
 * @param query
 * @returns {*}
 */

export const listInputTaskCheckScore = (query?: InputTaskCheckScoreQuery): AxiosPromise<InputTaskCheckScoreVO[]> => {
  return request({
    url: '/three/inputTaskCheckScore/list',
    method: 'get',
    params: query
  });
};

/**
 * 查询三录入-检查项评分细则信息详细
 * @param id
 */
export const getInputTaskCheckScore = (id: string | number): AxiosPromise<InputTaskCheckScoreVO> => {
  return request({
    url: '/three/inputTaskCheckScore/' + id,
    method: 'get'
  });
};

/**
 * 新增三录入-检查项评分细则信息
 * @param data
 */
export const addInputTaskCheckScore = (data: InputTaskCheckScoreForm) => {
  return request({
    url: '/three/inputTaskCheckScore',
    method: 'post',
    data: data
  });
};

/**
 * 修改三录入-检查项评分细则信息
 * @param data
 */
export const updateInputTaskCheckScore = (data: InputTaskCheckScoreForm) => {
  return request({
    url: '/three/inputTaskCheckScore',
    method: 'put',
    data: data
  });
};

/**
 * 删除三录入-检查项评分细则信息
 * @param id
 */
export const delInputTaskCheckScore = (id: string | number | Array<string | number>) => {
  return request({
    url: '/three/inputTaskCheckScore/' + id,
    method: 'delete'
  });
};
