import request from '@/utils/request';
import { AxiosPromise } from 'axios';
import { BanVO, BanForm, BanQuery } from '@/api/park/ban/types';

/**
 * 查询禁限控目录列表
 * @param query
 * @returns {*}
 */

export const listBan = (query?: BanQuery): AxiosPromise<BanVO[]> => {
  return request({
    url: '/park/ban/list',
    method: 'get',
    params: query
  });
};

/**
 * 查询禁限控目录详细
 * @param id
 */
export const getBan = (id: string | number): AxiosPromise<BanVO> => {
  return request({
    url: '/park/ban/' + id,
    method: 'get'
  });
};

/**
 * 新增禁限控目录
 * @param data
 */
export const addBan = (data: BanForm) => {
  return request({
    url: '/park/ban',
    method: 'post',
    data: data
  });
};

/**
 * 修改禁限控目录
 * @param data
 */
export const updateBan = (data: BanForm) => {
  return request({
    url: '/park/ban',
    method: 'put',
    data: data
  });
};

/**
 * 删除禁限控目录
 * @param id
 */
export const delBan = (id: string | number | Array<string | number>) => {
  return request({
    url: '/park/ban/' + id,
    method: 'delete'
  });
};
